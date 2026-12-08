# Jenkins Shared Library

A modular **Jenkins Shared Library** written in **Groovy** to standardise and reuse common CI/CD pipeline stages across multiple application repositories 

## Repository Structure

    ├── vars/
│   ├── buildJar.groovy       # Compiles and packages Java Maven artifacts
│   ├── buildimage.groovy     # Builds and tags Docker images
│   ├── dockerLogin.groovy    # Authenticates Jenkins with a Docker registry
│   └── dockerPush.groovy     # Pushes tagged Docker images to a registry
├── src/                      # Helper Groovy classes and object-oriented pipeline logic
└── lib/                      # External dependencies
          
